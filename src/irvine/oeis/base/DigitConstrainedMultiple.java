package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Least positive multiples accepted by a decimal digit condition.
 * @author Gregory Morse
 */
public class DigitConstrainedMultiple extends AbstractSequence {
  /** Additional condition beyond the allowed digits and the modulus. */
  protected enum Mode {
    /** No additional condition. */
    ANY,
    /** Digit sum is zero modulo the divisor. */
    MOD_SUM,
    /** The sum of the squares of the digits is zero modulo the divisor. */
    MOD_SQUARES,
    /** Sum of digit factorials equals the divisor. */
    FACTORIAL,
    /** Digit sum exceeds the divisor. */
    SUM_GREATER,
    /** At least one digit is 1. */
    CONTAINS_ONE,
    /** Both digits 6 and 7 are present. */
    CONTAINS_SIX_AND_SEVEN,
    /** Digits are weakly decreasing. */
    DECREASING,
    /** All nonzero digits are equal. */
    SINGLE_NONZERO,
    /** At most two distinct digits. */
    TWO_DIGITS,
    /** Digit sum equals a specified target. */
    EXACT_SUM,
    /** Every allowed digit occurs. */
    ALL_ALLOWED
  }

  private static final int ALL_DIGITS = 1023;
  private static final int[] FACTORIALS = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
  private static final int[][] PAIRS = pairs();

  private static int[][] pairs() {
    final int[] ids = new int[1 << 10];
    Arrays.fill(ids, -1);
    int size = 0;
    for (int mask = 0; mask < ids.length; ++mask) {
      if (Integer.bitCount(mask) <= 2) {
        ids[mask] = size++;
      }
    }
    final int[][] transitions = new int[size][10];
    for (int mask = 0; mask < ids.length; ++mask) {
      if (ids[mask] >= 0) {
        for (int d = 0; d < 10; ++d) {
          transitions[ids[mask]][d] = ids[mask | (1 << d)];
        }
      }
    }
    return transitions;
  }

  private final Mode mMode;
  private final boolean mProper;
  private final int mAllowed;
  private int mN;
  private int mGeneration = 0;
  private int[] mSeen = new int[0];
  private int[] mParent = new int[0];
  private byte[] mDigit = new byte[0];
  private int[] mQueue = new int[0];

  /**
   * Choose the allowed digits and acceptance rule.
   * @param offset first sequence index
   * @param mode additional condition
   * @param allowed allowed digits, with bit d denoting digit d
   * @param proper exclude the modulus itself
   */
  protected DigitConstrainedMultiple(final int offset, final Mode mode, final int allowed, final boolean proper) {
    super(offset);
    mN = offset - 1;
    mMode = mode;
    mAllowed = allowed;
    mProper = proper;
  }

  /**
   * Choose a rule using all digits, allowing the modulus itself.
   * @param offset first sequence index
   * @param mode additional condition
   */
  protected DigitConstrainedMultiple(final int offset, final Mode mode) {
    this(offset, mode, ALL_DIGITS, false);
  }

  /**
   * Return the modulus for the given index.
   * @param n index
   * @return modulus
   */
  protected int modulus(final int n) {
    return n;
  }

  /**
   * Return the allowed digit mask at the given index.
   * @param n index
   * @return digit mask
   */
  protected int allowed(final int n) {
    return mAllowed;
  }

  private int auxCount(final int m, final int target) {
    switch (mMode) {
      case MOD_SUM:
      case MOD_SQUARES:
        return m;
      case FACTORIAL:
        return Math.addExact(m, 1);
      case SUM_GREATER:
        return Math.addExact(m, 2);
      case CONTAINS_ONE:
        return 2;
      case CONTAINS_SIX_AND_SEVEN:
        return 4;
      case DECREASING:
      case SINGLE_NONZERO:
        return 10;
      case TWO_DIGITS:
        return PAIRS.length;
      case EXACT_SUM:
      case ALL_ALLOWED:
        return Math.addExact(target, 1);
      default:
        return 1;
    }
  }

  private int step(final int m, final int aux, final int digit, final int allowed, final int target) {
    switch (mMode) {
      case MOD_SUM:
        return (int) ((aux + (long) digit) % m);
      case MOD_SQUARES:
        return (int) ((aux + (long) digit * digit) % m);
      case FACTORIAL:
        final int weight = FACTORIALS[digit];
        return weight <= m - aux ? aux + weight : -1;
      case SUM_GREATER:
        return (int) Math.min(m + 1L, aux + (long) digit);
      case CONTAINS_ONE:
        return digit == 1 ? 1 : aux;
      case CONTAINS_SIX_AND_SEVEN:
        return aux | (digit == 6 ? 1 : digit == 7 ? 2 : 0);
      case DECREASING:
        return digit <= aux ? digit : -1;
      case SINGLE_NONZERO:
        if (digit == 0) {
          return aux;
        }
        return aux == 0 || aux == digit ? digit : -1;
      case TWO_DIGITS:
        return PAIRS[aux][digit];
      case EXACT_SUM:
        return digit <= target - aux ? aux + digit : -1;
      case ALL_ALLOWED:
        return aux | (1 << Integer.bitCount(allowed & ((1 << digit) - 1)));
      default:
        return 0;
    }
  }

  private boolean accept(final int m, final int aux, final int target) {
    switch (mMode) {
      case MOD_SUM:
      case MOD_SQUARES:
        return aux == 0;
      case FACTORIAL:
        return aux == m;
      case SUM_GREATER:
        return aux > m;
      case CONTAINS_ONE:
        return aux != 0;
      case CONTAINS_SIX_AND_SEVEN:
        return aux == 3;
      case EXACT_SUM:
      case ALL_ALLOWED:
        return aux == target;
      default:
        return true;
    }
  }

  private void allocate(final int capacity) {
    if (mSeen.length < capacity) {
      final int size = (int) Math.min(Integer.MAX_VALUE, Math.max((long) capacity, 2L * mSeen.length));
      mSeen = new int[size];
      mParent = new int[size];
      mDigit = new byte[size];
      mQueue = new int[size];
    }
    if (mGeneration == Integer.MAX_VALUE) {
      Arrays.fill(mSeen, 0);
      mGeneration = 0;
    }
    ++mGeneration;
  }

  private Z word(final int node) {
    final StringBuilder reverse = new StringBuilder();
    for (int k = node; k >= 0; k = mParent[k]) {
      reverse.append((char) ('0' + mDigit[k]));
    }
    return new Z(reverse.reverse().toString());
  }

  @Override
  public Z next() {
    mN = Math.incrementExact(mN);
    final int m = modulus(mN);
    final int allowed = allowed(mN);
    return multiple(m, allowed, (1 << Integer.bitCount(allowed)) - 1);
  }

  /**
   * Search for the least positive multiple satisfying the chosen rule.
   * @param m divisor
   * @param allowed allowed digit mask
   * @param target auxiliary acceptance state for exact-sum and all-digit rules
   * @return the multiple, or -1 if none exists
   */
  protected Z multiple(final int m, final int allowed, final int target) {
    if (m <= 0) {
      return Z.NEG_ONE;
    }
    final int initial = mMode == Mode.DECREASING ? 9 : 0;
    final int ordinary = Math.multiplyExact(m, auxCount(m, target));
    // Keep an extra path for prefixes of the forbidden word. Ordinary states
    // then describe exactly the words that no longer equal that prefix.
    final String excluded = mProper ? Integer.toString(m) : "";
    final int[] residues = new int[excluded.length()];
    final int[] auxes = new int[excluded.length()];
    allocate(Math.addExact(ordinary, excluded.length()));
    int head = -1;
    int tail = 0;
    while (head < tail) {
      final int parent = head < 0 ? -1 : mQueue[head];
      final int pos = parent < 0 ? 0 : parent >= ordinary ? parent - ordinary + 1 : -1;
      final int residue = parent < 0 ? 0 : pos < 0 ? parent % m : residues[pos - 1];
      final int aux = parent < 0 ? initial : pos < 0 ? parent / m : auxes[pos - 1];
      for (int digit = parent < 0 ? 1 : 0; digit < 10; ++digit) {
        if ((allowed & (1 << digit)) == 0) {
          continue;
        }
        final int nextAux = step(m, aux, digit, allowed, target);
        if (nextAux < 0) {
          continue;
        }
        final int nextResidue = (int) ((10L * residue + digit) % m);
        final boolean prefix = pos >= 0 && pos < excluded.length() && excluded.charAt(pos) == '0' + digit;
        final int next = prefix ? ordinary + pos : nextAux * m + nextResidue;
        if (mSeen[next] != mGeneration) {
          mSeen[next] = mGeneration;
          mParent[next] = parent;
          mDigit[next] = (byte) digit;
          if (prefix) {
            residues[pos] = nextResidue;
            auxes[pos] = nextAux;
          }
          if ((!prefix || pos + 1 < excluded.length()) && nextResidue == 0 && accept(m, nextAux, target)) {
            return word(next);
          }
          mQueue[tail++] = next;
        }
      }
      ++head;
    }
    return Z.NEG_ONE;
  }
}

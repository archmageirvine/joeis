package irvine.oeis.a106;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A106421 Smallest number beginning with 1 and having exactly n prime divisors counted with multiplicity.
 * @author Gregory Morse
 */
public class A106421 extends AbstractSequence {

  private final int mDigit;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first number of prime factors
   * @param digit required leading decimal digit
   */
  protected A106421(final int offset, final int digit) {
    super(offset);
    mDigit = digit;
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A106421() {
    this(0, 1);
  }

  @Override
  public Z next() {
    // Enumerate products in order, retaining the largest prime factor.
    final TreeMap<Z, Z> queue = new TreeMap<>();
    queue.put(Z.ONE.shiftLeft(++mN), Z.TWO);
    while (true) {
      final Map.Entry<Z, Z> entry = queue.pollFirstEntry();
      final Z t = entry.getKey();
      if (Functions.LEADING_DIGIT.i(t) == mDigit) {
        return t;
      }
      final Z p = entry.getValue();
      // Either advance the largest odd prime, or append another copy
      // of it to the odd part in place of a 2 (start with 3).
      if (!p.equals(Z.TWO)) {
        final Z q = Functions.NEXT_PRIME.z(p);
        queue.put(t.divide(p).multiply(q), q);
      }
      if (t.isEven()) {
        final Z q = p.equals(Z.TWO) ? Z.THREE : p;
        queue.put(t.divide2().multiply(q), q);
      }
    }
  }
}

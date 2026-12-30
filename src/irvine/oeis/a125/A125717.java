package irvine.oeis.a125;

import java.util.function.LongUnaryOperator;

import irvine.oeis.recur.RecamanWalk;

/**
 * A125717 a(0)=0; thereafter a(n) = the smallest nonnegative integer not already in the sequence such that a(n-1) is congruent to a(n) (mod n).
 * @author Gregory Morse
 */
public class A125717 extends RecamanWalk {

  private final LongUnaryOperator mModulus;

  /**
   * Construct a sequence.
   * @param offset initial index and term
   * @param modulus modulus as a function of the index
   */
  protected A125717(final int offset, final LongUnaryOperator modulus) {
    super(offset, offset);
    mModulus = modulus;
  }

  /** Construct the sequence. */
  public A125717() {
    this(0, n -> n);
  }

  @Override
  protected long step(final long n, final long x) {
    final long m = mModulus.applyAsLong(n);
    long t = x % m;
    while (!available(t)) {
      t += m;
    }
    return t;
  }
}

package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A376205 Prime indices of triangular numbers k such that k + 1 and k - 2 are not prime.
 * @author Gregory Morse
 */
public class A376205 extends FilterSequence {

  /**
   * Construct the sequence.
   * @param prime require at least one of the two numbers to be prime
   */
  protected A376205(final boolean prime) {
    super(1, new A000040(), p -> {
      final Z k = p.multiply(p.add(1)).divide2();
      return (k.add(1).isProbablePrime() || k.subtract(2).isProbablePrime()) == prime;
    });
  }

  /** Construct the sequence. */
  public A376205() {
    this(false);
  }
}

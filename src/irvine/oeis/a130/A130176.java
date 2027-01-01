package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A130176 Numbers n with property that the largest prime factor is a Sophie Germain prime.
 * @author Gregory Morse
 */
public class A130176 extends FilterSequence {

  /** Construct the sequence. */
  public A130176() {
    super(1, new A000027().skip(1), k -> Functions.GPF.z(k).multiply2().add(1).isProbablePrime());
  }
}

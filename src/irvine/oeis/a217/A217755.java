package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A217755 Numbers n such that ((n^2 + n)/2)^2 + 1 is prime.
 * @author Gregory Morse
 */
public class A217755 extends FilterSequence {

  /** Construct the sequence. */
  public A217755() {
    super(1, new A000027(), k -> Functions.TRIANGULAR.z(k).square().add(1).isProbablePrime());
  }
}

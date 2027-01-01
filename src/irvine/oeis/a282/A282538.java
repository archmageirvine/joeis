package irvine.oeis.a282;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A282538 Odd integers n with the property that the largest prime factor of n^2+4 is less than n.
 * @author Gregory Morse
 */
public class A282538 extends FilterSequence {

  /** Construct the sequence. */
  public A282538() {
    super(1, new A000027(), k -> k.isOdd() && Functions.GPF.z(k.square().add(4)).compareTo(k) < 0);
  }
}

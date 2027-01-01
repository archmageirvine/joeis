package irvine.oeis.a202;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A202089 Numbers n such that n^2 and (n+1)^2 have same digit sum.
 * @author Gregory Morse
 */
public class A202089 extends FilterSequence {

  /** Construct the sequence. */
  public A202089() {
    super(1, new A000027(), n -> Functions.DIGIT_SUM.z(n.square()).equals(Functions.DIGIT_SUM.z(n.add(1).square())));
  }
}

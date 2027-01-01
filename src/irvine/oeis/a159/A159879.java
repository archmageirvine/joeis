package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A159879 Numbers n such that digit sum of n^2 is 2*(digit sum of n).
 * @author Gregory Morse
 */
public class A159879 extends FilterSequence {

  /** Construct the sequence. */
  public A159879() {
    super(1, new A001477(), n -> Functions.DIGIT_SUM.z(n.square()).equals(Functions.DIGIT_SUM.z(n).multiply2()));
  }
}

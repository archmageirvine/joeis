package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a032.A032020;

/**
 * A364465 Number of subsets of {1..n} with all different first differences of elements.
 * @author Gregory Morse
 */
public class A364465 extends PartialSumSequence {

  /** Construct the sequence. */
  public A364465() {
    super(0, new PrependSequence(new PartialSumSequence(0, new A032020()), Z.ONE));
  }
}

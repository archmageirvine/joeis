package irvine.oeis.a252;

import irvine.math.group.TotientPreimages;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartialSumSequence;

/**
 * A252649 Number of positive integers that are less than or equal to n and have a primitive root.
 * @author Gregory Morse
 */
public class A252649 extends PartialSumSequence {

  /** Construct the sequence. */
  public A252649() {
    super(1, new LambdaSequence(1, n -> TotientPreimages.hasGenerator(Z.valueOf(n)) ? Z.ONE : Z.ZERO));
  }
}

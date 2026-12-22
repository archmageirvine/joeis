package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291128 Number of defective parking functions of length n and defect two.
 * @author Gregory Morse
 */
public class A291128 extends LambdaSequence {

  /** Construct the sequence. */
  public A291128() {
    super(3, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 2));
  }
}

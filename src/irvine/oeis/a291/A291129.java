package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291129 Number of defective parking functions of length n and defect three.
 * @author Gregory Morse
 */
public class A291129 extends LambdaSequence {

  /** Construct the sequence. */
  public A291129() {
    super(4, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 3));
  }
}

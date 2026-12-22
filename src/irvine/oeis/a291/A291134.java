package irvine.oeis.a291;

import irvine.oeis.DefectiveParkingFunctions;
import irvine.oeis.LambdaSequence;

/**
 * A291134 Number of defective parking functions of length n and defect eight.
 * @author Gregory Morse
 */
public class A291134 extends LambdaSequence {

  /** Construct the sequence. */
  public A291134() {
    super(9, n -> DefectiveParkingFunctions.count(Math.toIntExact(n), 8));
  }
}

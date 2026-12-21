package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A296350 List of numbers k such that the determinant of the Bordered Lights Out matrix BL_k is nonzero.
 * @author Gregory Morse
 */
public class A296350 extends FilterSequence {

  /** Construct the sequence. */
  public A296350() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      (n.add(1).mod(Z.valueOf(5)).compareTo(Z.valueOf(0)) > 0) && (n.add(1).mod(Z.valueOf(6))
        .compareTo(Z.valueOf(0)) > 0));
  }
}

package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A296352 List of numbers k such that the determinant of the Unordered Lights Out matrix UBL_k is nonzero.
 * @author Gregory Morse
 */
public class A296352 extends FilterSequence {

  /** Construct the sequence. */
  public A296352() {
    super(1, new LambdaSequence(3, Z::valueOf), n ->
      (n.mod(Z.valueOf(5)).compareTo(Z.valueOf(0)) > 0) && (n.mod(Z.valueOf(6))
        .compareTo(Z.valueOf(0)) > 0));
  }
}

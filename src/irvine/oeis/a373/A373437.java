package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A373437 Integers k such that sigma(sigma(2*k))=2*sigma(sigma(k)); sigma=A000203.
 * @author Gregory Morse
 */
public class A373437 extends FilterSequence {

  /** Construct the sequence. */
  public A373437() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, Functions.SIGMA.z(1, n.multiply(2))).equals(Functions.SIGMA.z(1,
        Functions.SIGMA.z(1, n)).multiply(2)));
  }
}

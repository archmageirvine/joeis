package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A229978 Numbers k such that (2*k+1) + phi(2*k+1) &lt;= sigma(2*k+1).
 * @author Gregory Morse
 */
public class A229978 extends FilterSequence {

  /** Construct the sequence. */
  public A229978() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, n.multiply(2).add(1)).compareTo(Functions.PHI.z(n.multiply(2).add(1)).add(n
        .multiply(2)).add(1)) > 0);
  }
}

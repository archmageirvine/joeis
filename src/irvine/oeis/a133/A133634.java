package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A133634 Nonprime numbers k such that binomial(k+p,k) mod k = 1, where p=4.
 * @author Gregory Morse
 */
public class A133634 extends FilterSequence {

  /** Construct the sequence. */
  public A133634() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.isProbablePrime()) && Functions.BINOMIAL.z(n.add(4), n).mod(n).equals(Z.valueOf(1)));
  }
}

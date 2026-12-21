package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A339911 Numbers k &gt; 1 for which bigomega(k) &lt;= bigomega(k-1)/2, where bigomega gives the number of prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A339911 extends FilterSequence {

  /** Construct the sequence. */
  public A339911() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).multiply2().compareTo(Functions.BIG_OMEGA.z(n.subtract(1))) <= 0);
  }
}

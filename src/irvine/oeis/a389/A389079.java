package irvine.oeis.a389;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A389079 Odd nonsquarefree numbers k such that {sum of unitary divisors of k} plus {sum of squarefree divisors of k} &gt;= 2*k.
 * @author Gregory Morse
 */
public class A389079 extends FilterSequence {

  /** Construct the sequence. */
  public A389079() {
    super(1, new A005408(), k -> {
      final Z rad = Functions.RAD.z(k);
      return !rad.equals(k) && Functions.USIGMA1.z(k).add(Functions.SIGMA1.z(rad)).compareTo(k.multiply2()) >= 0;
    });
  }
}

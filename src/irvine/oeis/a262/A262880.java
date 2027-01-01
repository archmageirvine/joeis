package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A262880 Number of ordered ways to write n as w*(w+1)/2 + x^3 + y^3 + 2*z^3 with w &gt; 0, 0 &lt;= x &lt;= y and z &gt;= 0.
 * @author Gregory Morse
 */
public class A262880 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A262880() {
    super(1,
      2,
      k -> k.pow(3),
      k -> Functions.TRIANGULAR.z(k.add(1)),
      k -> k.pow(3).multiply2());
  }
}

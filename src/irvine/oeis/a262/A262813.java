package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A262813 Number of ordered ways to write n as x^3 + y^2 + z*(z+1)/2 with x &gt;= 0, y &gt;=0 and z &gt; 0.
 * @author Gregory Morse
 */
public class A262813 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A262813() {
    super(1, k -> k.pow(3), Z::square, k -> Functions.TRIANGULAR.z(k.add(1)));
  }
}

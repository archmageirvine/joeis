package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.oeis.SumRepresentationSequence;

/**
 * A262982 Number of ordered ways to write n as x^4 + phi(y^2) + z*(z+1)/2 with x &gt;= 0, y &gt; 0 and z &gt; 0, where phi(.) is Euler's totient function given by A000010.
 * @author Gregory Morse
 */
public class A262982 extends A262979 {

  /** Construct the sequence. */
  public A262982() {
    super(new SumRepresentationSequence(0, k -> k.pow(4), k -> Functions.TRIANGULAR.z(k.add(1))));
  }
}

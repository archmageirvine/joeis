package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A262985 Number of ordered ways to write n as 2^x + phi(y^2) + z*(z+1)/2 with x, y and z positive integers, where phi(.) is Euler's totient function given by A000010.
 * @author Gregory Morse
 */
public class A262985 extends A262979 {

  /** Construct the sequence. */
  public A262985() {
    super(new SumRepresentationSequence(0, k -> Z.TWO.pow(k.add(1)), k -> Functions.TRIANGULAR.z(k.add(1))));
  }
}

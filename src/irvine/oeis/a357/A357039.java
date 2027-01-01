package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.a099.A099302;

/**
 * A357039 Number of integer solutions to x' = 2n, where x' is the arithmetic derivative of x.
 * @author Gregory Morse
 */
public class A357039 extends A099302 {

  /** Construct the sequence. */
  public A357039() {
    super();
    setOffset(1);
  }

  @Override
  public Z next() {
    final Z result = super.next();
    super.next();
    return result;
  }
}

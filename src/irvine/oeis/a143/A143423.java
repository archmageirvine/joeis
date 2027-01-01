package irvine.oeis.a143;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.a002.A002202;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A143423 Least even number k such that phi(k) = n, where n runs through the values (A002202) taken by phi.
 * @author Gregory Morse
 */
public class A143423 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A143423() {
    super(1, new A002202(), t -> InverseEuler.inversePhi(t).stream().filter(Z::isEven).findFirst().orElseThrow());
  }
}

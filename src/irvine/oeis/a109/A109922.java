package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.oeis.a003.A003418;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A109922 a(n) = floor(lcm(1,2,...n)/(1+2+...+n)).
 * @author Gregory Morse
 */
public class A109922 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A109922() {
    super(1, new A003418().skip(1), (n, v) -> v.divide(Functions.TRIANGULAR.z(n)));
  }
}

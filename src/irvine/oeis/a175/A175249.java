package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a018.A018252;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175249 Noncomposites (A008578) with nonprime (A018252) subscripts.
 * @author Gregory Morse
 */
public class A175249 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A175249() {
    super(1, new A018252(), n -> n.isOne() ? Z.ONE : Functions.PRIME.z(n.subtract(1)));
  }
}

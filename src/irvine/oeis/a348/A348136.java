package irvine.oeis.a348;

import irvine.oeis.a000.A000030;
import irvine.oeis.a235.A235795;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A348136 Irregular triangle read by rows T(n,k) in which row n lists the first digit of every term of the trajectory of n in Collatz problem including the trajectory [1, 4, 2, 1] for n = 1.
 * @author Gregory Morse
 */
public class A348136 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A348136() {
    super(1, new A235795(), new A000030()::a);
  }
}

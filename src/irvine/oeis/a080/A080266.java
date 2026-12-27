package irvine.oeis.a080;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080266 a(n) = A080301(A080263(n)).
 * @author Gregory Morse
 */
public class A080266 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080266() {
    super(0, new A080263(), t -> Functions.LOCAL_CATALAN_RANK.z(t.bitLength() / 2, t));
  }
}

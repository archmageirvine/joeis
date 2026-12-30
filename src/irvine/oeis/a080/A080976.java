package irvine.oeis.a080;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080976 a(n) = A080301(A080973(n)).
 * @author Gregory Morse
 */
public class A080976 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080976() {
    super(0, new A080973(), t -> Functions.LOCAL_CATALAN_RANK.z(t.bitLength() / 2, t));
  }
}

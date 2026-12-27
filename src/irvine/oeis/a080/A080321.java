package irvine.oeis.a080;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080321 a(n) = A080301(A080318(n)).
 * @author Gregory Morse
 */
public class A080321 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080321() {
    super(0, new A080318(), t -> Functions.LOCAL_CATALAN_RANK.z(t.bitLength() / 2, t));
  }
}

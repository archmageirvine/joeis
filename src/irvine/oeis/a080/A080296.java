package irvine.oeis.a080;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080296 a(n) = A080301(A080293(n)).
 * @author Gregory Morse
 */
public class A080296 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080296() {
    super(0, new A080293(), t -> Functions.LOCAL_CATALAN_RANK.z(t.bitLength() / 2, t));
  }
}

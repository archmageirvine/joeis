package irvine.oeis.a080;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080271 a(n) = A080301(A080268(n)).
 * @author Gregory Morse
 */
public class A080271 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080271() {
    super(0, new A080268(), t -> Functions.LOCAL_CATALAN_RANK.z(t.bitLength() / 2, t));
  }
}

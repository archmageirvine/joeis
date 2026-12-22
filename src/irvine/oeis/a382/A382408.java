package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.oeis.a144.A144338;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A382408 a(n) is the number of terms in A071174 whose radical is A144338(n).
 * @author Gregory Morse
 */
public class A382408 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A382408() {
    super(1, new A144338(), v -> Functions.BINOMIAL.z(v.subtract(1), v.subtract(Functions.OMEGA.z(v))));
  }
}

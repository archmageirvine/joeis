package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A171269 Intersection of A171267 and A171268.
 * @author Georg Fischer
 */
public class A171269 extends FilterSequence {

  /** Construct the sequence. */
  public A171269() {
    super(1, new A171267(), p -> p.modPow(Functions.DIGIT_PRODUCT.z(p), Z.TEN.pow(Functions.DIGIT_LENGTH.i(p))).equals(p));
  }
}

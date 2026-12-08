package irvine.oeis.a260;

import irvine.oeis.LudicSieve;
import irvine.oeis.triangle.LambdaArray;

/**
 * A260718 Square array A260717 transposed.
 * @author Gregory Morse
 */
public class A260718 extends LambdaArray {

  /** Construct the sequence. */
  public A260718() {
    this(new LudicSieve());
  }

  private A260718(final LudicSieve ludic) {
    super(1, 1, 1, -1, (r, c) -> ludic.survivor(c, r));
  }
}

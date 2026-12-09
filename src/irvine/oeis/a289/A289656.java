package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.a293.A293551;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A289656 Triangle read by rows: row n gives the first n terms of the binomial transform of the n-th row of A116672.
 * A116672.
 * @author Gregory Morse
 */
public class A289656 extends LambdaTriangle {

  /** Construct the sequence. */
  public A289656() {
    this(new A293551());
  }

  private A289656(final A293551 model) {
    super(1, 1, 0, (n, k) -> k == 0 ? Z.ONE : model.a(k, n));
  }
}

package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.a050.A050446;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A373660 Triangle read by rows: T(n, k) = (-1)^k*binomial(n, k) * A050446(n, n - k).
 * @author Gregory Morse
 */
public class A373660 extends LambdaTriangle {

  /** Construct the sequence. */
  public A373660() {
    this(new A050446());
  }

  private A373660(final A050446 array) {
    super(0, (n, k) -> Functions.BINOMIAL.z(n, k).multiply(array.get(n.longValue(), (long) n - k))
      .multiply((k & 1) == 0 ? 1 : -1));
  }
}

package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.a025.A025487;

/**
 * A249773 Number of Abelian groups that attain the maximum number of invariant factors among those whose order is A025487(n).
 * @author Gregory Morse
 */
public class A249773 extends A249771 {

  private final A025487 mOrders = new A025487();

  /** Construct the sequence. */
  public A249773() {
    setOffset(1);
  }

  @Override
  public Z next() {
    final Z[] values = row(mOrders.next());
    return values.length == 0 ? Z.ONE : values[values.length - 1];
  }
}

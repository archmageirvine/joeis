package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A124171 Sequence obtained by reading the triangles shown below by rows.
 * @author Gregory Morse
 */
public class A124171 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A124171() {
    super(1, 1, 1, 1, n -> Functions.TRIANGULAR.i(n), (n, k) -> Z.valueOf(k));
  }
}

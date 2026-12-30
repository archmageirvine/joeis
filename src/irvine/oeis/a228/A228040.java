package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A228040 Decimal expansion of sum of reciprocals, row 2 of Wythoff array, W = A035513.
 * @author Gregory Morse
 */
public class A228040 extends RapidRationalSum {

  /** Construct the sequence. */
  public A228040() {
    super(0, 3, 3, k -> new Q(Z.ONE, Functions.LUCAS.z(k)));
  }
}

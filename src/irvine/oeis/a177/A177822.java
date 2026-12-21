package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.oeis.triangle.LambdaTable;

/**
 * A177822 Sub-triangle of A008292: terms with square indices.
 * @author Gregory Morse
 */
public class A177822 extends LambdaTable {

  /** Construct the sequence. */
  public A177822() {
    super(0, 0, n -> new Integer[] {0, Functions.SQRT.i(n)}, (n, k) -> Functions.EULERIAN1.z(n + 1, k * k));
  }
}

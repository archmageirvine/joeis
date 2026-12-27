package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorRows;

/**
 * A238899 Irregular triangle read by rows: row n lists divisors of n-th Lucas number A000032(n).
 * @author Gregory Morse
 */
public class A238899 extends DivisorRows {

  /** Construct the sequence. */
  public A238899() {
    super(0, 0, n -> divisors(Functions.LUCAS.z(n)));
  }
}

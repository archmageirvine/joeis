package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a013.A013929;
import irvine.oeis.transform.IncreasingBrackets;

/**
 * A378033 Greatest nonsquarefree number &lt;= n, or 1 if there is none (the case n &lt;= 3).
 * @author Gregory Morse
 */
public class A378033 extends IncreasingBrackets {

  /** Construct the sequence. */
  public A378033() {
    super(1, new A000027(), new A013929(), Mode.LOWER, Z.ONE);
  }
}

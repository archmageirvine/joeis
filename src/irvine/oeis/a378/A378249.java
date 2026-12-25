package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001597;
import irvine.oeis.transform.IncreasingBrackets;

/**
 * A378249 Least perfect power &gt; prime(n).
 * @author Gregory Morse
 */
public class A378249 extends IncreasingBrackets {

  /** Construct the sequence. */
  public A378249() {
    super(1, new A000040(), new A001597(), Mode.UPPER, Z.ONE);
  }
}

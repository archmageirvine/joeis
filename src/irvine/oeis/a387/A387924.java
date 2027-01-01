package irvine.oeis.a387;

import irvine.oeis.a001.A001694;
import irvine.oeis.a376.A376719;

/**
 * A387924 Number of k &lt;= n such that both rad(k) | n and rad(k)^2 | k, where rad = A007947.
 * @author Gregory Morse
 */
public class A387924 extends A376719 {

  /** Construct the sequence. */
  public A387924() {
    super(new A001694());
  }
}

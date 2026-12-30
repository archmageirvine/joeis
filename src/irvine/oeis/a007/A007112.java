package irvine.oeis.a007;

import irvine.oeis.transform.InverseEulerTransform;

/**
 * A007112 Number of connected unlabeled graphs with n nodes and degree &gt;= 3.
 * @author Gregory Morse
 */
public class A007112 extends InverseEulerTransform {

  /** Construct the sequence. */
  public A007112() {
    super(1, new A007111().skip(1));
  }
}

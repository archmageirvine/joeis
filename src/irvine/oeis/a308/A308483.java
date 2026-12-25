package irvine.oeis.a308;

import irvine.oeis.triangle.FareyRowCells;

/**
 * A308483 Irregular triangle read by rows: T(n,k) = Farey(n,k+1) - Farey(n,k) where Farey(n,k) = A006842(n,k)/A006843(n,k).
 * @author Gregory Morse
 */
public class A308483 extends FareyRowCells {
  /** Construct the sequence. */
  public A308483() {
    super(4);
  }
}

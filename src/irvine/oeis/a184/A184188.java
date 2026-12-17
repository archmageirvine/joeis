package irvine.oeis.a184;

import irvine.oeis.triangle.ArraySelector;

/**
 * A184188 Half the number of (n+1)X(n+1) binary arrays with no 2X2 subblock containing exactly one 1.
 * @author Gregory Morse
 */
public class A184188 extends ArraySelector {

  /** Construct the sequence. */
  public A184188() {
    super(1, new A184197(), 1, n -> new int[] {n + 1, n + 1});
  }
}

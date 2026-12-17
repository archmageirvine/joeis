package irvine.oeis.a209;

import irvine.oeis.triangle.ArraySelector;

/**
 * A209375 1/4 the number of (n+1)X(n+1) 0..2 arrays with every 2X2 subblock having distinct edge sums.
 * @author Gregory Morse
 */
public class A209375 extends ArraySelector {

  /** Construct the sequence. */
  public A209375() {
    super(1, new A209382(), 1, n -> new int[] {n, n});
  }
}

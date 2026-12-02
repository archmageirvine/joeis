package irvine.oeis.a185;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;

/**
 * A185521 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock singular.
 * @author Gregory Morse
 */
public class A185521 extends BlockConstraintArray {

  /** Construct the sequence. */
  public A185521() {
    super(1, 2, 2, 3, Rule.SINGULAR, false);
  }
}

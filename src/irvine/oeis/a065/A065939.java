package irvine.oeis.a065;

import irvine.math.q.Q;

/**
 * A065939 Position of sqrt(n) in the mapping N2QuQR2 given in A065937.
 * @author Gregory Morse
 */
public class A065939 extends A065938 {

  @Override
  Q map(final int root, final Q tail) {
    // x in the full Stern-Brocot tree corresponds to x/(1+x) in the left subtree.
    final Q x = tail.multiply(2).add(root);
    return x.divide(x.add(1));
  }
}

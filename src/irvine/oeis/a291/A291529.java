package irvine.oeis.a291;

import irvine.oeis.triangle.ForestHeightProfile;

/**
 * A291529 Number F(n,h,t) of forests of t (unlabeled) rooted identity trees with n vertices such that h is the maximum of 0 and the tree heights; triangle of triangles F(n,h,t), n&gt;=0, h=0..n, t=0..n-h, read by layers, then by rows.
 * @author Gregory Morse
 */
public class A291529 extends ForestHeightProfile {
  /** Construct the sequence. */
  public A291529() {
    super(Mode.IDENTITY);
  }
}

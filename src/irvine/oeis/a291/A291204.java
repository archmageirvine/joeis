package irvine.oeis.a291;

import irvine.oeis.triangle.ForestHeightProfile;

/**
 * A291204 Number F(n,h,t) of forests of t labeled rooted trees with n vertices such that the root of each subtree contains the subtree's minimal label and h is the maximum of 0 and the tree heights; triangle of triangles F(n,h,t), n&gt;=0, h=0..n, t=0..n-h, read by layers, then by rows.
 * @author Gregory Morse
 */
public class A291204 extends ForestHeightProfile {
  /** Construct the sequence. */
  public A291204() {
    super(Mode.MINIMUM_ROOT);
  }
}

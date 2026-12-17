package irvine.oeis.a032;

/**
 * A032157 "CGK" (necklace, element, unlabeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032157 extends A032156 {

  @Override
  protected long colors(final int k) {
    return k == 1 ? 2 : 1;
  }
}

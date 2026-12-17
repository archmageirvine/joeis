package irvine.oeis.a032;

/**
 * A032158 "CGK" (necklace, element, unlabeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032158 extends A032156 {

  @Override
  protected long colors(final int k) {
    return k;
  }
}

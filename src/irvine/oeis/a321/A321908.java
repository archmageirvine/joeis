package irvine.oeis.a321;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TableauShapeMoments;

/**
 * A321908 If y is the integer partition with Heinz number n, then a(n) = |y|! / syt(y), where syt(y) is the number of standard Young tableaux of shape y.
 * @author Gregory Morse
 */
public class A321908 extends LambdaSequence {

  /** Construct the sequence. */
  public A321908() {
    super(1, TableauShapeMoments::heinzHookProduct);
  }
}

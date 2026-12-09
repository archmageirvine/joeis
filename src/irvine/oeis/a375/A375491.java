package irvine.oeis.a375;

import irvine.factor.factor.Jaguar;
import irvine.math.group.SquarefreeGroupCount;
import irvine.oeis.a005.A005117;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A375491 Number of groups of order m where m is the n-th squarefree number.
 * @author Gregory Morse
 */
public class A375491 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A375491() {
    super(new A005117(), n -> SquarefreeGroupCount.count(Jaguar.factor(n).toZArray()));
  }
}

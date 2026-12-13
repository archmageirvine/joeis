package irvine.oeis.a357;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A357138
 * @author Gregory Morse
 */
public class A357138 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A357138() {
    super(0, 0, p -> Z.valueOf(Arrays.stream(CompositionParts.runLengths(p)).min().orElse(0)));
  }
}

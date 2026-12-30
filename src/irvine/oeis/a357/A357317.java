package irvine.oeis.a357;

import java.util.List;

import irvine.oeis.a356.A356784;

/**
 * A357317 Inventory count sequence: record what you see and where it is located.
 * @author Gregory Morse
 */
public class A357317 extends A356784 {

  @Override
  protected void append(final List<Integer> terms, final int value, final List<Integer> positions) {
    terms.add(positions.size());
    terms.add(value);
    terms.addAll(positions);
  }
}

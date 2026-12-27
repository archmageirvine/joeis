package irvine.oeis.a339;

/**
 * A339065 Number of unlabeled loopless multigraphs with n edges rooted at two noninterchangeable vertices.
 * @author Gregory Morse
 */
public class A339065 extends A339063 {
  protected A339065(final boolean ordered) {
    super(ordered);
  }

  /** Construct the sequence. */
  public A339065() {
    this(true);
  }

  @Override
  protected boolean hasMultipleEdges() {
    return true;
  }
}
